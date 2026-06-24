# BFHL REST API — Spring Boot

Java Spring Boot REST API for the Bajaj Finserv Health Limited (BFHL) Qualifier.

## Endpoints

| Method | Route    | Description                         |
|--------|----------|-------------------------------------|
| POST   | /bfhl    | Process array and return categories |
| GET    | /health  | Health check                        |

## Request / Response

### POST /bfhl

**Request:**
```json
{ "data": ["a", "1", "334", "4", "R", "$"] }
```

**Response:**
```json
{
  "is_success": true,
  "user_id": "john_doe_17091999",
  "email": "john@xyz.com",
  "roll_number": "ABCD123",
  "odd_numbers": ["1"],
  "even_numbers": ["334", "4"],
  "alphabets": ["A", "R"],
  "special_characters": ["$"],
  "sum": "339",
  "concat_string": "Ra"
}
```

## Customise Your Details

Edit `src/main/resources/application.properties` or set environment variables:

| Property              | Env Variable       | Default            |
|-----------------------|--------------------|--------------------|
| `bfhl.user-id`        | `BFHL_USER_ID`     | `john_doe_17091999`|
| `bfhl.email`          | `BFHL_EMAIL`       | `john@xyz.com`     |
| `bfhl.roll-number`    | `BFHL_ROLL_NUMBER` | `ABCD123`          |

**user-id format:** `full_name_ddmmyyyy`  
Example: `ravi_sharma_01012004`

## Build & Run

```bash
# Build (produces target/bfhl-api-1.0.0.jar)
mvn clean package -DskipTests

# Run (port 8080)
java -jar target/bfhl-api-1.0.0.jar

# Run tests
mvn test
```

## Hosting (Render / Railway)

1. Push to GitHub.
2. Create a new **Web Service** on Render or Railway.
3. Set **Build Command:** `mvn clean package -DskipTests`
4. Set **Start Command:** `java -jar target/bfhl-api-1.0.0.jar`
5. Set environment variables `BFHL_USER_ID`, `BFHL_EMAIL`, `BFHL_ROLL_NUMBER`.
6. Deploy — your endpoint will be `https://<your-service>.onrender.com/bfhl`

## concat_string Logic

1. Collect every individual alphabetical character from the input (in order).
2. Reverse the concatenated string.
3. Apply alternating case — uppercase at index 0, lowercase at index 1, etc.

Example: `["A","ABCD","DOE"]` → chars `AABCDDOE` → reversed `EODDCBAA` → alternating `EoDdCbAa`
