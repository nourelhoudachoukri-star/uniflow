# UniFlow sur Minikube

Commandes PowerShell, depuis la racine du projet. Le fichier .env contient DB_PASSWORD.
secret.yaml est un exemple : ne pas l'appliquer.

~~~powershell
minikube start --driver=docker
docker build -t uniflow:1.0 .
minikube image load uniflow:1.0
kubectl apply -f kubernetes/namespace.yaml
$pw = (Get-Content .env | Select-String '^DB_PASSWORD=').ToString().Split('=',2)[1]
kubectl create secret generic uniflow-secret -n uniflow --from-literal=DB_PASSWORD=$pw
kubectl apply -f kubernetes/configmap.yaml -f kubernetes/postgres-service.yaml -f kubernetes/postgres-statefulset.yaml -f kubernetes/deployment.yaml -f kubernetes/service.yaml
kubectl rollout status deployment/uniflow -n uniflow
kubectl port-forward -n uniflow service/uniflow 8081:8080
~~~

Application : http://localhost:8081

Réplicas : kubectl scale deployment/uniflow -n uniflow --replicas=3

Rollback : kubectl rollout undo deployment/uniflow -n uniflow
