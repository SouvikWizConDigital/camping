# Camping Information & Booking APIs

This service exposes REST APIs to retrieve camping information, calculate budgets, and notify availability via email.

All APIs are built using **Spring WebFlux** and return **reactive responses** where applicable.

---

## Base URLs

/getinfo
/getbudgets
/availability


---

## 1️⃣ Get Camping Information

### Endpoint


### Description
Retrieves all required information for the booking flow, including:
- Languages
- Category groups and categories
- Facilities
- Product list (used later for budget calculation)

This endpoint is typically called **at the beginning of the booking flow**.

### Query Parameters

| Name | Type | Required | Default | Description |
|----|----|----|----|----|
| `lang` | String | No | `es` | Language code for localized responses |

### Example Request


### Success Response
- **HTTP 200 OK**
- Body: `CampingInfo` object

### Not Found Response
- **HTTP 404 Not Found**

---

## 2️⃣ Calculate Budgets

### Endpoint


### Description
Calculates budget options based on:
- Selected categories
- Stay dates
- Guest composition
- Optional facilities
- Product list received from `/getinfo`

This endpoint must be executed **only after all booking sections are completed**.

### Query Parameters

| Name | Type | Required | Default | Description |
|----|----|----|----|----|
| `categoryIds` | List<Integer> | Yes | — | Selected category IDs |
| `checkin` | String | Yes | — | Check-in date (`yyyy-MM-dd`) |
| `checkout` | String | Yes | — | Check-out date (`yyyy-MM-dd`) |
| `facilityIds` | List<Integer> | No | — | Selected facility IDs |
| `guestAges` | List<Integer> | Yes | — | Ages of all guests (adults as `18`) |
| `idProperty` | String | No | `23` | Property identifier |
| `lang` | String | No | `es` | Language code |

### Request Body

| Name | Type | Required | Description |
|----|----|----|----|
| `productList` | ProductRequest | Yes | Full product list returned from `/getinfo` |

### Example Request


```json
{
  "productList": [
    {
      "productId": 101,
      "productName": "Bungalow Premium"
    }
  ]
}
```

POST /email/availability
