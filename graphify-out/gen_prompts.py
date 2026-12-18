import json
from pathlib import Path
spec = Path('C:/Users/rizal/.gemini/config/skills/graphify/references/extraction-spec.md').read_text(encoding='utf-8')
prompt_template = spec.split('```')[1].strip()

uncached = Path('graphify-out/.graphify_uncached.txt').read_text(encoding='utf-8').splitlines()
docs = uncached[:24]
images = uncached[24:]

chunks = []
if docs:
    chunks.append(docs)
for img in images:
    chunks.append([img])

for i, chunk in enumerate(chunks, 1):
    chunk_path = Path(f'd:/Docs/GitHub/hmdm-android/graphify-out/.graphify_chunk_{i:02d}.json').resolve()
    file_list = '\n'.join(chunk)
    prompt = prompt_template.replace('FILE_LIST', file_list).replace('CHUNK_NUM', str(i)).replace('TOTAL_CHUNKS', str(len(chunks))).replace('DEEP_MODE', 'false').replace('CHUNK_PATH', str(chunk_path))
    Path(f'graphify-out/.prompt_{i:02d}.txt').write_text(prompt, encoding='utf-8')
print(f'Generated {len(chunks)} prompts.')
