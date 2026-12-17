#!/bin/bash

SITE_NAME=mysite
PORT=8080
SITE_DIR=/var/www/$SITE_NAME

sudo apt update
sudo apt install -y nginx curl

sudo mkdir -p $SITE_DIR
echo "<h1>Hello from $SITE_NAME</h1>" | sudo tee $SITE_DIR/index.html > /dev/null

sudo tee /etc/nginx/sites-available/$SITE_NAME > /dev/null <<CONF
server {
    listen $PORT;
    root $SITE_DIR;
    index index.html;
}
CONF

sudo ln -sf /etc/nginx/sites-available/$SITE_NAME /etc/nginx/sites-enabled/$SITE_NAME
sudo nginx -t
sudo systemctl restart nginx

curl http://localhost:$PORT
