# SEKAR STUDIO — AI Engine Integration Plan

Version: 0.2 planning baseline

## Product requirement

The app must eventually generate images and videos inside SEKAR STUDIO. A button or prompt form alone is not an AI engine. Do not label any feature as generation-ready until an actual inference request produces an image/video and the output is saved to the user's gallery.

The user prefers a zero-cost solution. Design for free/open-source local inference first; any hosted provider must be clearly optional, disclose quotas and account/API-key requirements, and never silently incur charges.

## Device target

The supplied Android model code 23049PCD8G corresponds to POCO F5, powered by Snapdragon 7+ Gen 2, Adreno 725, with a 12 GB RAM / 256 GB storage configuration reported by the user. The exact remaining free storage must be checked on-device before downloading models.

## Photo engine candidate

Evaluate the open-source Android project Local Dream (https://github.com/xororz/local-dream):
- The project README describes Stable Diffusion 1.5 on Snapdragon NPU architectures Hexagon V68 or newer.
- Its README says SDXL NPU support targets Snapdragon 8 Gen 3 and newer; do not assume SDXL is appropriate for this handset.
- CPU/GPU inference supports SD 1.5 and imported SDXL MNN packages, with large models requiring substantially more memory.
- It is a standalone Android app/source project, not a drop-in SDK. Integration into this app requires source-level porting or a deliberate bridge; do not claim it has already been integrated.
- Verify actual Hexagon/QNN compatibility on the exact POCO F5 firmware before selecting NPU mode. Keep an MNN CPU/GPU fallback where feasible.

Initial target: SD 1.5 at 512×512, conservative steps, one generation at a time, thermal/memory checks, explicit model download/import and storage accounting.

## Photo engine milestones

1. Add a model manager and a runtime capability check.
2. Select an SD 1.5 model whose license permits the intended use; show model name, file size, source, license, and required free storage before download.
3. Integrate a real inference runtime. A successful build is not proof of inference.
4. Implement text-to-image and image-to-image with prompt, negative prompt, seed, steps, guidance, strength, and progress/cancel.
5. Save outputs via MediaStore and show them in My Gallery.
6. Test generation on the actual phone; record elapsed time, peak memory if available, temperature/thermal behavior, and failure modes.

## Video engine milestones

Do not promise local text/image-to-video until a model/runtime is selected and benchmarked on the device. Start with deterministic image motion (pan/zoom/parallax) plus MP4 export as a non-generative editing feature. Treat AI image-to-video as a separate later milestone; it is likely to require a hosted service or much stronger hardware. Clearly label the difference.

## SEKAR identity consistency

Use the approved fictional Sekar character master specification in docs/SEKAR_CHARACTER_MASTER.md. For image consistency, plan a compatible SD 1.5 checkpoint plus a properly licensed character LoRA or reference-conditioning workflow. A text prompt alone cannot guarantee the same face across generations.

## Current app status

Current Photo and Video tabs are UI foundations only. They select and preview a local image and accept prompt text; they do not perform AI inference or export MP4. The Sekar tab is also a UI prototype, not a rigged 3D character. Preserve this truthful status in UI copy and release notes.
