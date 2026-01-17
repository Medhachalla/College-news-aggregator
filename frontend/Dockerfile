# ----- build stage -----
FROM node:20-alpine AS builder
WORKDIR /app

# Accept build argument for API URL
ARG VITE_API_URL=http://localhost:8080/api
ENV VITE_API_URL=$VITE_API_URL

# copy package files and install
COPY package.json package-lock.json* ./
RUN npm ci --silent || npm install --silent

# copy source and build
COPY . .
RUN npm run build

# ----- production stage -----
FROM node:20-alpine
WORKDIR /app

# Copy built files from builder
COPY --from=builder /app/dist ./dist
COPY --from=builder /app/package.json ./

# Install only vite for preview server
RUN npm install --silent vite

EXPOSE 5173

# Use Vite's preview server (handles SPA routing automatically)
CMD ["npx", "vite", "preview", "--host", "0.0.0.0", "--port", "5173"]
