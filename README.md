# restAssuredWithWireMock
test api service through wiremock

პირველ რიგში ტესტების გაშვებისთვის საჭიროა ლოკალურად გაშვებული იყოს docker engine 
შემდეგ PowerShell ის ტერმინალიდან დაგვჭირდება შემდეგი ბრძანების გაშვება: 

docker run -d -p 8080:8080 wiremock/wiremock:3.3.1

რომელიც pull ს გაუკეთებს აღნიშნული კონტეინერის იმიჯს dockerHub იდან
და შემდეგ დასტარტავს კონტეინერს რომელიც წვდომადი იქნება შესაბამის პორტზე.(localhost:8080)
