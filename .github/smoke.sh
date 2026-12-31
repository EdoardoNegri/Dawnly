# Installs the old and the new release build one after the other and runs the night and the alarm in both.
P=com.example.sunwakeup
adb root; sleep 3; adb wait-for-device
adb shell settings put global window_animation_scale 0
shot() { adb exec-out screencap -p > s.png; convert s.png -resize 180x -quality 60 s.jpg; echo "IMG $1 $(base64 -w0 s.jpg)"; }
fg() { adb shell dumpsys activity activities | grep -m1 -E "topResumedActivity|mResumedActivity" | tr -s ' '; }
for v in old new; do
  adb logcat -c
  adb install -r $v.apk
  adb shell pm grant $P android.permission.POST_NOTIFICATIONS
  adb shell am start -W -n $P/.MainActivity | grep -E "Status|TotalTime"; sleep 6
  echo "CHECK $v main: $(fg)"; shot $v-main
  adb shell am start-foreground-service -n $P/.service.WindDownService --ez skipEvening true --ez preview false; sleep 8
  echo "CHECK $v night prefs: $(adb shell cat /data/data/$P/shared_prefs/sun_wakeup.xml | tr -d '\n' | cut -c1-900)"
  adb shell am force-stop $P
  adb shell am start -W -n $P/.MainActivity > /dev/null; sleep 3
  adb shell am start-foreground-service -n $P/.service.WakeService -a $P.action.WAKE_START --el alarmAt 0 --ez preview true; sleep 9
  echo "CHECK $v alarm lead-up: $(fg)"; shot $v-sunrise
  echo "CHECK $v sound: $(adb shell dumpsys audio | grep -c 'USAGE_ALARM.*state:started')"
  adb shell am start-foreground-service -n $P/.service.WakeService -a $P.action.WAKE_DISMISS; sleep 3
  echo "CHECK $v after stop: services $(adb shell dumpsys activity services $P | grep -c ServiceRecord)"
  echo "CHECK $v crashes: $(adb logcat -d | grep -cE 'FATAL EXCEPTION|Process $P .*died')"
  adb logcat -d | grep -A12 "FATAL EXCEPTION" | head -40
  adb logcat -d -s SunWakeup:W | head
done
