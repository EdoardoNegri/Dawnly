# Ideas

## Evening

- **To-do list at bedtime.** When the wind-down starts, prompt for a quick note of tomorrow's tasks. People who spent 5 minutes writing a to-do list fell asleep faster than people who wrote about what they'd already done (Scullin et al. 2018).
- **Breathing guide.** A slowly pulsing light to breathe along with, about 6 breaths a minute, for a few minutes before sleep.

## Night

- **Do Not Disturb.** *(Done: the Night page has it.)*
- **Wave or knock to see the time.** Without the clock always on, a hand waved over the top of the phone (proximity sensor) or a knock on the nightstand turns the screen on with the clock, which goes dark again after about 10 seconds. When the app wakes the screen itself, the lock screen doesn't flash first, as it does when the power button wakes it, and there's no button to find in the dark.
- **Always on only while charging.** Keep the clock on all night when the phone is plugged in, and fall back to showing it on wake when it's on battery.
- **Dark when face down or in a pocket.** With the clock always on, keep the screen off while the proximity sensor is covered, to save battery and stop light leaking out from under a pillow.
- **Dim further later in the night.** Lower the clock's brightness after a set time, say 1 a.m., or follow the room's light sensor so it is never too bright in a pitch-dark room.
- **Something for a double tap and a long press on the night clock.** Right now a tap only shows the time (or does nothing with the clock always on) and a swipe up unlocks, so these two are free. Some options: a double tap shows the battery and the next alarm for a moment, or brightens the clock briefly to read it; a long press starts or stops the night sound, or skips tomorrow's alarm (with a short confirmation so it can't happen by accident). They could be picked in the settings, as on the alarm screen.
- **Skip tomorrow's alarm from the notification.** A "Skip 7:00 alarm" button on the Night mode notification, and a Quick Settings tile to start the night or skip the alarm without opening the app.

## Morning

- **Change the sound partway through.** At a certain point the alarm could switch to a different sound, because maybe the birds don't wake you up.
- **Make turning off the alarm take some effort.** To actually stop the ringing you'd have to do something first, like solve a calculation or another small task.
- **"Get started" sub-menu.** After you wake up and tap "I'm up", show a short list of things to do to start the day well, for example drink a glass of water, open the curtains or go outside for daylight within 30 minutes, and move a little. Morning daylight is one of the best-supported ways to steady your body clock and feel more alert. *(Not built yet.)*
- **Get louder if the alarm isn't stopped.** After a few minutes of ringing, go to full volume and strong vibration. If the sunrise screen never managed to open, make sure the sound still plays, as a safety net for when the phone blocks the screen.
- **Keep the light while snoozing.** Hold the sunrise at a gentle level during a snooze instead of letting it drop, so you don't fall back into deep sleep, then carry on brightening.
- **Morning card after stopping.** Once the alarm is off, show the date, the weather and the first calendar event on the light until the phone is unlocked.
- **Follow the real sunrise.** Optionally time the sunrise to when the sun actually rises where you are, or pick its colours from a few presets such as warm candle, overcast or clear sky.

## Snooze and Stop, night through morning

What each button should do at each point of the night and morning, treated as one continuous run from bedtime to getting up.

| When | Snooze | Stop |
|---|---|---|
| **Night** (clock up, alarm still far off) | Not offered: there's nothing to postpone yet. | Ends the night: clock, night sound and Do Not Disturb go, the phone's settings come back. The morning alarm stays set, with a short "Alarm still set for 7:00" so it isn't mistaken for cancelling it. |
| **Lead-up** (sunrise and early sound before the alarm time) | Skips the lead-up: light, sound and vibration go quiet until the alarm time, then it rings as set. Doesn't count as one of the snoozes. *(Works like this today.)* | Asks one thing: "Skip today's alarm?" Yes cancels this morning only; No goes back. Waking before the alarm and stopping it shouldn't leave you without an alarm by mistake, nor ring again after you're up. |
| **Ringing** | Everything goes quiet for the snooze length (9 minutes in the research preset) and counts one snooze. When the limit is used up, Snooze disappears from the screen and the notification. *(Works like this today.)* See "Keep the light while snoozing" above. | Ends the morning for good: light, sound and vibration stop, the night ends too, and the next alarm is scheduled. *(Works like this today.)* With "Make turning off the alarm take some effort", the task comes first. |
| **Snoozed** | Not offered: already snoozed. The notification shows "Snoozed until 7:09". | Ends the morning, as when ringing. This is the "I'm awake anyway" button, so it must be on the notification and the lock screen without unlocking. |
| **Auto-stop** (nobody pressed anything) | — | Same as Stop, but with a notification left behind: "Alarm stopped by itself at 7:20", so a missed alarm is noticed. |

Open points:
- **Snooze length after the first one.** Keep it fixed, or make later snoozes shorter (9, then 5, then 3 minutes) so snoozing gets less comfortable.
- **What brings the alarm back after a snooze.** Today sound comes back over 1 minute and vibration follows its usual delay from that point. It could instead come back exactly where it left off, at full volume, since you've already been woken once.
- **Stop during the night by accident.** A long press, or Stop on the notification followed by a confirmation, so a half-asleep tap doesn't end the night.
- **Undo.** For about 10 seconds after Stop, an "Undo" on the notification brings the alarm back, in case it was pressed in your sleep.
