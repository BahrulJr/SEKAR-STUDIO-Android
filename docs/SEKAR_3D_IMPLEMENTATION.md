# SEKAR STUDIO — 3D Companion Implementation Plan

Status: foundation / asset pipeline (no rigged character asset integrated yet)
Target: Android phone, Snapdragon 7+ Gen 2 class, 12 GB RAM
First environment: elegant, comfortable bedroom
Visual target: photorealistic fictional adult digital human

## Product decision

Build a real-time 3D scene, not a pre-rendered video or an emoji. Sekar must be a rigged GLB/glTF character before touch zones, facial animation, wardrobe swaps, and locomotion can be truthfully called functional.

## First playable milestone

1. Render one optimized bedroom scene with a controllable camera.
2. Load one rigged Sekar GLB character in that scene.
3. Support idle, blink, look-at-camera, greeting, walk, turn, sit, and stand clips.
4. Add collision/navigation bounds so walking stays inside the room.
5. Add named nonsexual interaction colliders for hair/head, cheeks, hands, shoulders, back, waist, knees, and feet.
6. Add a quality selector: Performance / Balanced / High. Start on Balanced and reduce shadows, render scale, and hair complexity when frame time rises.
7. Keep chat/AI inference separate from the render loop.

## Character asset contract

Expected asset path: app/src/main/assets/sekar3d/sekar.glb

The GLB must contain:
- A humanoid skeleton with stable bone names and animation-ready skin weights.
- Facial blendshapes (blink, smile, shy, sad, surprised, speech) or a documented equivalent rig.
- Separate material slots for skin, eyes, hair, and clothing.
- Initial modest outfit: pearl-blue satin top with opaque lining and light-blue jeans.
- Idle, blink, look, greeting, walk, turn, sit, and stand animation clips.
- Named interaction nodes or a mapping document for touch hit zones.

Do not bake the character into the bedroom mesh. Keep character, room, and wardrobe independently replaceable.

## Bedroom scene brief

A cozy elegant bedroom with warm neutral walls, soft warm bedside lighting, a tidy bed, blue-plaid accent pillows, a small white plush rabbit with a blue bow, a small green plant, and uncluttered floor space for walking. Keep the room stylized-realistic with physically plausible materials but limit geometry and texture sizes for mobile performance.

## Mobile performance budget (initial targets, to be profiled)

- 30 FPS target on the first supported device; 60 FPS is optional.
- One character, one room, one active camera.
- Prefer baked/static lighting and one inexpensive real-time key light.
- Use compressed textures and mipmaps; avoid oversized 4K maps on mobile.
- Keep draw calls, transparent hair layers, and shadow-casting lights low.
- Pause or throttle animation when the app is backgrounded.
- Never run local image-generation inference concurrently with the 3D scene by default.

## Renderer evaluation gate

Before adding a renderer dependency, make a small proof-of-concept that:
- Builds with the repository's current Android Gradle/Compose versions.
- Loads a local GLB from app assets without network access.
- Releases renderer resources on Activity lifecycle changes.
- Works on the minimum Android API supported by the app.
- Exposes tap/pick results so touch colliders can be implemented.

Evaluate Filament-based rendering (including SceneView only if its current API and license fit) against a minimal custom renderer integration. Pin exact versions after the proof-of-concept builds in GitHub Actions. Do not add an unverified dependency or claim offline support until tested.

## Current repository truth

The current Sekar 3D tab is still a Compose prototype. Its touch buttons, outfit chips, and emotion chips update local UI state; the avatar graphic is an emoji. There is no GLB, renderer, walking, hit testing, voice, or AI chat integration yet.

## Acceptance criteria

- The displayed character is the approved Sekar identity, not a generic stock avatar.
- Face and proportions remain consistent across camera angles and outfit changes.
- User can walk Sekar around the bedroom and command sit/stand.
- Touch interactions use named hit zones, visible reactions, and nonsexual boundaries.
- Scene can run offline after assets are installed.
- Performance is measured on the actual target phone before enabling High quality.