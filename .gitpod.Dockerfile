FROM gitpod/workspace-java-17

RUN sudo apt-get update && sudo apt-get install -y \
    wget unzip xvfb libxi6 libgconf-2-4

RUN wget -q https://dl.google.com/linux/direct/google-chrome-stable_current_amd64.deb \
    && sudo dpkg -i google-chrome-stable_current_amd64.deb || sudo apt-get -f install -y
