# SEKAR — Character Master Specification

Version: 0.2  
Project: SEKAR STUDIO Android  
Character: Sekar (fictional adult character)

## Visual authority

The user-approved photorealistic Sekar portrait generated on 2026-12-30 is the current visual master. The user's supplied multi-view profile sheet is the anatomy, silhouette, hair, and wardrobe reference. Do not substitute a generic East/Southeast Asian character or an anime/cartoon design.

## Identity lock

- Adult fictional woman; character age 24.
- Petite stature; target height 150 cm and approximate weight 53 kg.
- Soft oval face with naturally full cheeks.
- Almond-shaped dark eyes; gentle, expressive gaze.
- Small natural-looking nose; soft pink natural lips.
- Long black hair with soft wispy bangs and natural loose waves.
- Light warm/neutral skin tone with realistic, subtle skin texture.
- Petite, proportional soft-hourglass silhouette; natural anatomy.
- Calm, warm, approachable expression.

## Rendering direction

Photorealistic digital human, not anime, chibi, illustration, plastic-looking game art, or exaggerated doll proportions. Preserve facial identity across front, three-quarter, profile, and rear views; expressions; lighting; and wardrobe changes.

Use physically plausible skin, eyes, hair strands, cloth weave, folds, shadows, and lighting. Avoid excessive smoothing, beauty-filter skin, over-sharpening, and artificial facial symmetry.

## Initial wardrobe

Start with the approved cream/pearl knit top and light-blue jeans from the visual references. Additional modest outfits (Pearl Blue, Lavender, Casual) are separate wardrobe assets and must not alter the face or body identity.

## 3D asset requirements

The actual companion model must be a rigged GLB/glTF digital human with:
- Body skeleton and animation-ready skin weights.
- Facial blendshapes or equivalent facial rig for blink, smile, shy, sad, surprised, and speech.
- Separate hair and modular clothing meshes/materials.
- Stable proportions and consistent facial topology.
- Nonsexual touch-response hit zones: hair/head, cheeks, hands, shoulders, back, waist, knees, and feet.
- Idle, blink, look-at-camera, head-turn, and gentle greeting animations.

## App implementation status

The current Android screen is a UI prototype. Touch buttons, emotion selection, and outfit selection update local UI state only. They are not yet connected to a 3D model, voice, or an AI chat service. Do not describe these placeholder controls as a working 3D avatar.

## Acceptance checks

1. Face remains recognizably the same in all views and expressions.
2. Body silhouette follows the profile reference without exaggeration.
3. Wardrobe changes do not change face, hair identity, or body proportions.
4. Character renders smoothly on the target Android device with quality/performance settings.
5. Touch responses remain nonsexual and visibly consent-aware.
