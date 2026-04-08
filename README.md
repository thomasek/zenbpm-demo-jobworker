# Demo Job Worker

## Run with Docker Compose

```bash
docker network create shared-net
docker compose up --build
```

Open:
- `http://localhost:8081/hello`
- `http://localhost:8081/actuator/health`

gRPC target from this container:
- `host.docker.internal:9090`

Stop:

```bash
docker compose down
```

## Connect with another Compose project

Both projects must use the same external network (`shared-net`).

In the second project's `docker-compose.yml`, add:

```yaml
services:
  other-app:
    networks:
      - shared-net

networks:
  shared-net:
    external: true
```

Then both sides can call each other by service name, for example:
- `http://app:8081` from the second project
- `http://other-app:PORT` from this project

## Subscribe to gRPC on host

If your BPM engine listens on host port `9090`, this compose file already maps
`host.docker.internal` to the Docker host and sets:

- `ZENBPM_GRPCHOST=host.docker.internal`
- `ZENBPM_GRPCPORT=9090`
- `ZENBPM_GRPCPLAINTEXT=true`

## Run with Docker only

```bash
docker build -t demo-jobworker .
docker run --rm -p 8081:8081 demo-jobworker
```
