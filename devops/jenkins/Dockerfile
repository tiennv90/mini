FROM jenkins/jenkins:2.577

COPY plugins.txt /usr/share/jenkins/ref/plugins.txt

RUN jenkins-plugin-cli \
    --plugin-file /usr/share/jenkins/ref/plugins.txt

COPY job-dsl /usr/share/jenkins/ref/job-dsl
COPY casc /usr/share/jenkins/ref/casc