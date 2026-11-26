# Coge la ultima version estable de nginx
FROM registry.access.redhat.com/ubi9/nginx-124:1-25.1726696143
USER root

ARG DIST_FOLDER=target/dist
ADD ${DIST_FOLDER} ./FWTUT_FTP
CMD ["nginx", "-c", "/etc/nginx/nginx.conf", "-g", "daemon off;"]
