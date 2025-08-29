-- Initialize database with sample data
USE digital_art_gallery;

-- Create tables if they don't exist (in case Spring Boot hasn't started yet)
CREATE TABLE IF NOT EXISTS artists (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE,
    biography TEXT,
    birth_date DATE,
    nationality VARCHAR(100)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS artworks (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    description TEXT,
    medium VARCHAR(100) NOT NULL,
    image_url VARCHAR(500),
    price DECIMAL(10,2),
    dimensions VARCHAR(50),
    category VARCHAR(100),
    year_created INT,
    is_available BOOLEAN DEFAULT TRUE,
    artist_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (artist_id) REFERENCES artists(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Insert sample artists (ignore if already exists)
INSERT IGNORE INTO artists (name, email, biography, birth_date, nationality) VALUES
('Vincent van Gogh', 'vincent@vangogh.com', 'Dutch Post-Impressionist painter known for his expressive use of color and brushwork.', '1853-03-30', 'Dutch'),
('Leonardo da Vinci', 'leonardo@davinci.com', 'Italian Renaissance polymath known for masterpieces like the Mona Lisa and The Last Supper.', '1452-04-15', 'Italian'),
('Pablo Picasso', 'pablo@picasso.com', 'Spanish painter and sculptor who co-founded the Cubist movement.', '1881-10-25', 'Spanish'),
('Frida Kahlo', 'frida@kahlo.com', 'Mexican artist known for her self-portraits and works inspired by Mexican folk culture.', '1907-07-06', 'Mexican'),
('Claude Monet', 'claude@monet.com', 'French Impressionist painter known for his series of Water Lilies and Haystacks.', '1840-11-14', 'French');

-- Insert sample artworks (ignore if already exists)
INSERT IGNORE INTO artworks (title, description, medium, image_url, price, dimensions, category, year_created, is_available, artist_id) VALUES
('Starry Night', 'A swirling night sky over a village, painted in Van Gogh distinctive style with bold brushstrokes and vibrant colors.', 'Oil on canvas', 'https://example.com/starry-night.jpg', 100000000.00, '73.7 cm x 92.1 cm', 'Post-Impressionism', 1889, true, 1),
('The Potato Eaters', 'A dark, somber painting depicting peasants sharing a meal, representing the hardships of rural life.', 'Oil on canvas', 'https://example.com/potato-eaters.jpg', 85000000.00, '82 cm x 114 cm', 'Post-Impressionism', 1885, true, 1),
('Mona Lisa', 'The world famous portrait of Lisa Gherardini, known for her enigmatic smile and mysterious gaze.', 'Oil on poplar', 'https://example.com/mona-lisa.jpg', 850000000.00, '77 cm x 53 cm', 'Renaissance', 1503, false, 2),
('The Last Supper', 'A mural painting depicting the biblical scene of Jesus announcing his betrayal to his disciples.', 'Tempera on gesso', 'https://example.com/last-supper.jpg', 500000000.00, '460 cm x 880 cm', 'Renaissance', 1498, false, 2),
('Guernica', 'A powerful anti-war painting created in response to the bombing of Guernica during the Spanish Civil War.', 'Oil on canvas', 'https://example.com/guernica.jpg', 200000000.00, '349.3 cm x 776.6 cm', 'Cubism', 1937, false, 3),
('Les Demoiselles d''Avignon', 'A revolutionary painting that helped launch the Cubist movement, featuring five female figures.', 'Oil on canvas', 'https://example.com/demoiselles.jpg', 150000000.00, '243.9 cm x 233.7 cm', 'Cubism', 1907, true, 3),
('Self-Portrait with Thorn Necklace', 'One of Frida Kahlo many self-portraits, featuring symbolic elements reflecting her pain and resilience.', 'Oil on canvas', 'https://example.com/frida-self-portrait.jpg', 75000000.00, '47 cm x 37 cm', 'Surrealism', 1940, true, 4),
('The Two Fridas', 'A double self-portrait showing two versions of the artist, representing her dual heritage and emotions.', 'Oil on canvas', 'https://example.com/two-fridas.jpg', 90000000.00, '173 cm x 173 cm', 'Surrealism', 1939, true, 4),
('Water Lilies', 'Part of Monet famous series capturing the beauty of his garden pond at different times and seasons.', 'Oil on canvas', 'https://example.com/water-lilies.jpg', 60000000.00, '200 cm x 425 cm', 'Impressionism', 1919, true, 5),
('Impression, Sunrise', 'The painting that gave Impressionism its name, depicting a sunrise over the port of Le Havre.', 'Oil on canvas', 'https://example.com/impression-sunrise.jpg', 120000000.00, '48 cm x 63 cm', 'Impressionism', 1872, false, 5);