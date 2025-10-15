# Chỉ cần image Consul chính thức
FROM consul:1.16.1

# Expose các port cần thiết
EXPOSE 8500 8600/udp

# Khởi chạy Consul agent chế độ dev
CMD ["agent", "-dev", "-client=0.0.0.0"]
