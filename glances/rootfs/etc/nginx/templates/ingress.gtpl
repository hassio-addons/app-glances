server {
    listen {{ .interface }}:{{ .port }} default_server;

    include /etc/nginx/includes/server_params.conf;
    include /etc/nginx/includes/proxy_params.conf;

    # Home Assistant shows this in a frame, which Glances denies by default.
    proxy_hide_header X-Frame-Options;
    add_header X-Frame-Options SAMEORIGIN always;

    location / {
        allow   172.30.32.2;
        deny    all;

        proxy_pass http://backend;
    }
}
