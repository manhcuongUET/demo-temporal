# Temporal Auction POC

Luồng:
1. Validate auction
2. Find winner
3. Charge winner
4. Refund losers
5. Notify users

Activity `chargeWinner` để throw exception để thấy retry/failure trên Temporal UI.

### Kiến trúc project

POC 3 phần chính:

```text
StarterApp  -> gửi yêu cầu start workflow
Temporal    -> lưu trạng thái, history, điều phối task
WorkerApp   -> nhận task từ Temporal và xử lý workflow/activity
```

Trong project Java, workflow mô phỏng quy trình đóng đấu giá:

```text
validateAuction
findWinner
chargeWinner
refundLosers
notifyUsers
```

Worker đăng ký workflow và activity vào task queue:

```text
auction-task-queue
```

Starter tạo workflow execution với workflow ID:

```text
auction-closing-001
```

### Kết quả

Khi chạy `WorkerApp`, worker kết nối thành công tới Temporal server và bắt đầu lắng nghe task queue.

Khi chạy `StarterApp`, workflow được tạo thành công và hiển thị trên Temporal UI. UI cho phép xem:

```text
Workflow ID
Run ID
Workflow status
Event history
Activity scheduled / started / completed / failed
Retry attempts
Failure reason
```

Activity `chargeWinner` được cố tình cho lỗi:

```text
Payment gateway timeout
```

## Note
Temporal phù hợp cho các quy trình nghiệp vụ có nhiều bước, cần độ tin cậy cao, cần retry, cần audit trail, và cần khả năng quan sát rõ ràng.


Một workflow ID có thể gắn với một auction cụ thể, ví dụ:

```text
auction-closing-{auctionId}
```