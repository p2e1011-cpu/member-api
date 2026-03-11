LV0 - AWS Budget 설정
Monthly Budget: $100
Alert Threshold: 80%
Email Notification: 설정 완료

스크린샷
https://cdn.discordapp.com/attachments/1454985457946464316/1480802035619205297/image.png?ex=69b2515d&is=69b0ffdd&hm=a0c2ed05ce04c81eed77a480174d120295f8e5f3c7e743cd7665c9a59e9c562f&

LV1 - Actuator Health Check
Health Endpoint

http://localhost:8080/actuator/health

응답 결과

{
"status": "UP"
}

https://cdn.discordapp.com/attachments/1454985457946464316/1480813501504159836/image.png?ex=69b25c0a&is=69b10a8a&hm=ab7e1ff13308a2153b5feb43e31ad6735b2b31ed24bc09e66ca3ddc1ed595a4b&

LV2 - Actuator Info
Actuator Info Endpoint URL

http://3.35.166.166:8080/actuator/info

응답 예시

{
"team-name": "your-team-name"
} 

https://cdn.discordapp.com/attachments/1454985457946464316/1480838458724319252/image.png?ex=69b1ca89&is=69b07909&hm=c6459227da0bb06a5cfc11be40a22b551d14705ce28200445143ee187fe098ae&

https://cdn.discordapp.com/attachments/1454985457946464316/1480839060015677520/image.png?ex=69b1cb18&is=69b07998&hm=8a1ad7d6223d357c6c01104d72b710522e7b16b7819f1f3fd3adf0349824c0b5&

Lv3 S3
Presigned URL
https://member-api-profile-rlawlsahr0789-260311.s3.ap-northeast-2.amazonaws.com/members/1/profile/674697dd-d354-4d5e-9ac4-e9b718697aec-%EB%B0%94%EC%9A%B4%EB%94%94.png?X-Amz-Security-Token=IQoJb3JpZ2luX2VjEI7%2F%2F%2F%2F%2F%2F%2F%2F%2F%2FwEaDmFwLW5vcnRoZWFzdC0yIkYwRAIgb4qUfW%2BZVpiRfYZvuPbS39HQPY6UCJ5MQ6fCh%2BI2uxkCIHtNFkr5D928zGEFAX6ykJZe4msnrYq5NT7TylXwO0xGKskFCFcQABoMOTkwODEwMzY2MDUwIgzpR4kF7PTGB7DLQ8UqpgXR1E5h4r4sd51roWX3Y9z5JSMX%2FKqqYqH8gY%2F2B7YdBq8sEuG88GMCNAc%2BHopMGIkzpHtBW1YULhjkhwYQpVBav97qVbGRAReDIr9dTU6Fi9DAwEJ16JPEnu%2Bt6KJiA%2F9DcSX60ghOf%2FcQaL2Y%2Bxnj9R%2BjTUSQ7y1TTgdpH6VLn5SBBjQqRkRxD%2B%2BBbG7K1zDukVP%2FKnFx8HiBho5FLwEYToyI22l6rQy8zEgF724L7hGravcxqodc0B3g19VWy6Sf30vnt2qW9eM%2BYjx5SwJtutxT0M86%2FM5VLFAw1b1JJOIGvijz6eddwsf%2BzZOAe99OkaBG81%2B28hq5zqrcfTvianNRvBl0OZRZajB0CEdKLPlGChYHpUegXF5s9q50zDR3CPGs3Fen9xtpIxmBEOxzdVg9t9VFiszGoS6UZa08kOojvSgKSrUS4BcjN6bKB%2FBHf9BAnp2SJH1iRa%2FyLscUsfhwzJ8AZPzXXFRBmeLQMPFwnBIPYtGxG0pQkotWgIX79vtf5MNlNSoVBaauSfVUb0PfniMt7y7v5%2B%2Fc0jONft1Spk5KM990F4ixDhfmAnFQd5f2mYLY8CmJ9nIK4EMrwWBXn%2FUGNt%2FCvkd12NY%2F5fq7nFaJQT4m%2BMKL%2BXsxdDTuqIaYjqwNNI4OiEjysRVCEUurDG1E4wAVgiw2l%2BIfQq6Tjn5AUxVg7NymwPozOzAAEL%2FqNk99FphtnoDyMeha8%2FSVYzeAI%2BGFkpLQJ7kQ%2FEcfr2m99lGZeSK4kXFsGy5%2BXxqYSM%2Bjbgqzur95hm5QHDHKEdYbzvFPyq1RkgRcR1VXrD2iHE3dJseZkYTkKkOEdeQX%2Bro4Y%2BcB0qQ%2Fjqir2WRkMJW%2BIvizvCowKZ8HYaQz7kx4Nc9xgFKxjfZW83OZZ%2BDebC8wmf%2FDzQY6sgFKkT%2FXE5vzhN7vjnZduqgTt%2FRlIfbP25HQUK%2BdallEJcPxh%2F0OPPcT56X0DvnisEum4NfR8UHvSRRQ9jPu9sSLNNwZq2uq3RMRA%2FM%2B8o3cTx0KjKXHTsSHMcdjVbTixa2%2Bk1xkvoqg6%2FYxXERaw2aAtCqiMGzTg8O9r3xN3spkzhWN7GQm4jz6aBjIZSUj5IDN6BInM372V8US%2BVj%2BXQ35gacopY9dNd8IQ3HHeBuwznAn&X-Amz-Algorithm=AWS4-HMAC-SHA256&X-Amz-Date=20260311T062735Z&X-Amz-SignedHeaders=host&X-Amz-Credential=ASIA6NMHGMBREQI5KRJH%2F20260311%2Fap-northeast-2%2Fs3%2Faws4_request&X-Amz-Expires=604800&X-Amz-Signature=a0859417fdea4af8d37e0f8992e548b2a5cdc66ada2cbf27d963fd9a2f3c4f8a

만료 시간
2026-03-18T06:27:35.796108831