Clone this repository into your machine

Make sure you are in the root of the project

//Run below command to spin up necessary sql and aerospike servers
docker compose up -d

// Run below command to build project locally

mvn clean install -U

// Run the below command to run the application

java -jar {Path of target/bookmyshow-1.0-SNAPSHOT.jar} server {Path of local.yml}


OR

// Setup Intellij Configuration 

server {Path to local.yml} in program arguments

// Curl for create Event
postman request POST 'http://localhost:8080/v1/event/create' \
--header 'Content-Type: application/json' \
--body '{
"eventType": "MOVIE",
"venue": "Banglore",
"seatsList": [
{
"seatNumber": "A1",
"price": 1500,
"seatType": "RECLINER"
},
{
"seatNumber": "A2",
"price": 1500,
"seatType": "RECLINER"
},
{
"seatNumber": "A3",
"price": 1500,
"seatType": "REGULAR"
},
{
"seatNumber": "A4",
"price": 800,
"seatType": "REGULAR"
}
]
}'

// Curl for Book Event Use event Id as response of previous event

postman request POST 'http://localhost:8080/v1/booking/create/' \
--header 'Content-Type: application/json' \
--header 'X-USER_ID: user-12345' \
--body '{
"sessionId":"U123",
"eventId": "E_1764348078060_0C75AA",
"seatsList": ["A4"]
}'

// Curl to confirm booking

postman request POST 'http://localhost:8080/v1/booking/confirm' \
--header 'Content-Type: application/json' \
--body '{
"bookingId": "U123",
"transactionReference": "TXN-abc123xyz",
"paymentStatus": "SUCCESS",
"slaInSeconds": -1
}'

// Curl for get Event
postman request 'http://localhost:8080/v1/event/E_1764348078060_0C75AA' \
--header 'Accept: application/json'

// Curl for get Seats for an event
postman request 'http://localhost:8080/v1/event/seats/E_1764348078060_0C75AA' \
--header 'Accept: application/json'

