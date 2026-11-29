FROM node:24.15.0-bookworm-slim AS dependencies
WORKDIR /app
COPY package.json package-lock.json .nvmrc ./
RUN npm ci --omit=dev --ignore-scripts --no-audit --no-fund

FROM dependencies AS checked
COPY scripts/ scripts/
COPY preview/ preview/
COPY test/ test/
COPY evidence/lang/ evidence/lang/
RUN npm --offline test

FROM checked AS preview
COPY canonical/ canonical/
USER node
EXPOSE 4174
CMD ["node", "scripts/serve.mjs", "--port", "4174"]
