# SEKAR STUDIO

SEKAR STUDIO is an Android-first creative workspace prototype for local photo and video workflows.

## Current status

- Responsive web preview: Photo Studio, Video Studio, Character Lab, Gallery.
- Local image selection and browser preview.
- UI prototype only: AI inference, model downloads, MP4 rendering, and persistent gallery are not implemented yet.

## Preview

GitHub Pages is configured through the workflow in `.github/workflows/pages.yml`. After the first successful deployment, open the Pages URL shown in **Settings → Pages** or in the Actions deployment summary.

## Planned Android architecture

- Kotlin + Jetpack Compose shell.
- Local model/runtime evaluation for supported Qualcomm devices.
- Photo generation first; image-to-video effects and MP4 export as a staged feature.
- Room/MediaStore for local project metadata and media.
- Explicit model manager, storage checks, thermal and memory safeguards.

## Important

The web preview is not an AI generator. It does not upload selected images; previews use browser-local object URLs.
