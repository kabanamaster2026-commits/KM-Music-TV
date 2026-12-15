from PIL import Image
from pathlib import Path

root = Path(__file__).resolve().parents[1]
source = root / "app/src/main/res/drawable-nodpi/km_music_logo.webp"
out = root / "app/src/main/res/drawable-nodpi"
im = Image.open(source).convert("RGBA")
pixels = im.load()
for y in range(im.height):
    for x in range(im.width):
        r, g, b, _ = pixels[x, y]
        level = max(r, g, b)
        alpha = max(0, min(255, round((level - 5) * 255 / 62)))
        pixels[x, y] = (r, g, b, alpha)
im.save(out / "km_music_logo_transparent.png", optimize=True)
# Adaptive launcher foreground: extra transparent padding keeps the artwork
# comfortably inside Android's circular/squircle mask and visually smaller.
canvas = Image.new("RGBA", (1080, 1080), (0, 0, 0, 0))
mark = im.resize((650, 650), Image.Resampling.LANCZOS)
canvas.alpha_composite(mark, ((1080 - 650) // 2, (1080 - 650) // 2))
canvas.save(out / "km_music_icon_transparent.png", optimize=True)
