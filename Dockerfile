FROM ubuntu:latest
LABEL authors="Jérôme"

ENTRYPOINT ["top", "-b"]