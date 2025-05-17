# 1:1 verify for the volunteer tent

## The problem

Checks volunteers in for a shift so coordinators know who is actually on the ground. Volunteers are in a hurry and in a good mood. Do not annoy them with strict settings for a low-stakes check.

## What this does

Compares a live capture with one reference photo for the volunteer and says pass or fail, with the reason.

Both images go through `FaceDetector.detect`, each must contain exactly one face, the live one has to clear the liveness limit, and then the two templates are compared with `FaceDetector.similarity`. Liveness is checked before the match on purpose, so a spoof never gets a similarity score.

Built on the on-device FaceOnLive SDK ([Android SDK](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness SDK](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)). Nothing is uploaded for the check itself.

## Try it

- **SDK:** Grab `facerecognitionsdk.aar` from https://github.com/FaceOnLive/Face-Recognition-SDK-Android and drop it in `app/libs/`.
- **Licence:** Request a licence with your device's machine code (`FaceSdk.machineCode(context)`), then add `face.license=...` to `local.properties`.
- **Build:** Android Studio Hedgehog or newer with JDK 17. Open the project and wait for the sync.
- **Device:** Run it on a real arm64 phone. The emulator camera is not good enough for liveness.
- **Try it:** Pick a reference photo and a live photo; the result shows up under the buttons.

## FAQ

**Why is the threshold lower?**
The stakes are lower. A false accept costs a wrong tick on a roster, not a security incident.

**Is the score comparable between phones?**
Roughly, but camera quality shifts it. Tune your threshold on the handsets you will really deploy.

## More from FaceOnLive

Related: [idv-agent](https://github.com/faceonlive/idv-agent) runs ID document reading, liveness and 1:1 matching end to end if you want more than the on-device check. More on-device and server SDKs are at https://solutions.faceonlive.si.
