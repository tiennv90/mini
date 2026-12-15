def services = [
        'order-service',
        'parcel-service',
        'shipment-service',
        'demo-service'
]

services.each { service ->

    pipelineJob(service) {

        definition {
            cpsScm {
                scm {
                    git {
                        remote {
                            url('https://github.com/tiennv90/mini.git')
                        }
                        branch('main')
                    }
                }

                scriptPath("devops/jenkins/pipelines/${service}/Jenkinsfile")
            }
        }
    }
}