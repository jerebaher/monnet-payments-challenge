# API Documentation

## Interactive Documentation
Visit **http://localhost:8080/swagger-ui.html** for interactive API documentation where you can:
- Browse all endpoints
- Test API calls directly in the browser
- View request/response schemas
- See example requests and responses

## Key Endpoints

### Artists
- `GET /api/artists` - Get all artists
- `POST /api/artists` - Create new artist
- `GET /api/artists/{id}` - Get artist by ID
- `PUT /api/artists/{id}` - Update artist
- `DELETE /api/artists/{id}` - Delete artist
- `GET /api/artists/search?keyword={keyword}` - Search artists

### Artworks
- `GET /api/artworks` - Get all artworks
- `POST /api/artworks` - Create new artwork
- `GET /api/artworks/{id}` - Get artwork by ID
- `GET /api/artworks/artist/{artistId}` - Get artworks by artist
- `GET /api/artworks/search?keyword={keyword}` - Search artworks
- `GET /api/artworks/category/{category}` - Filter by category
- `GET /api/artworks/price-range?minPrice={min}&maxPrice={max}` - Filter by price

## Sample Data Examples

### Create Artist:
```json
{
  "name": "Vincent van Gogh",
  "email": "vincent@vangogh.com",
  "biography": "Dutch Post-Impressionist painter",
  "birthDate": "1853-03-30",
  "nationality": "Dutch"
}
```

### Create Artwork:
```json
{
  "title": "Starry Night",
  "description": "A swirling night sky over a village",
  "medium": "Oil on canvas",
  "imageUrl": "https://example.com/starry-night.jpg",
  "price": 100000000.00,
  "dimensions": "73.7 cm × 92.1 cm",
  "category": "Post-Impressionism",
  "yearCreated": 1889,
  "artistId": 1
}
```

## Sample Data

The application comes pre-loaded with famous artists and their masterpieces:
- **Vincent van Gogh** - Starry Night, The Potato Eaters
- **Leonardo da Vinci** - Mona Lisa, The Last Supper  
- **Pablo Picasso** - Guernica, Les Demoiselles d'Avignon
- **Frida Kahlo** - Self-Portrait with Thorn Necklace, The Two Fridas
- **Claude Monet** - Water Lilies, Impression Sunrise

## Testing the API

### Quick Test Commands
```bash
# Get all artists
curl http://localhost:8080/api/artists

# Get all artworks
curl http://localhost:8080/api/artworks

# Get specific artist
curl http://localhost:8080/api/artists/1

# Search artists
curl "http://localhost:8080/api/artists/search?keyword=van"

# Get artworks by category
curl http://localhost:8080/api/artworks/category/Post-Impressionism
```

## Error Handling

The API includes comprehensive error handling with proper HTTP status codes and detailed error messages for validation failures and resource not found scenarios.

### Error Response Format
```json
{
  "timestamp": "2023-12-01T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Artist not found with id: 999",
  "path": "/api/artists/999"
}
```

### Validation Error Format
```json
{
  "timestamp": "2023-12-01T10:30:00",
  "status": 400,
  "error": "Validation Failed",
  "message": "Input validation failed",
  "path": "/api/artists",
  "validationErrors": {
    "name": "Name is required",
    "email": "Invalid email format"
  }
}
```