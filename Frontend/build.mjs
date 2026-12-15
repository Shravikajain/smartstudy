import { cp, mkdir, writeFile } from "node:fs/promises";

const outputDirectory = new URL("./dist/", import.meta.url);
await mkdir(outputDirectory, { recursive: true });

for (const file of ["index.html", "style.css", "app.js"]) {
  await cp(new URL(`./${file}`, import.meta.url), new URL(`./dist/${file}`, import.meta.url));
}

const apiUrl = process.env.SMARTSTUDY_API_URL ?? "";
await writeFile(
  new URL("./dist/api-config.js", import.meta.url),
  `window.SMARTSTUDY_API_URL = ${JSON.stringify(apiUrl)};\n`,
  "utf8",
);
