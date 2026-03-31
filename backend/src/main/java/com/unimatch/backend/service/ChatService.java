package com.unimatch.backend.service;

import com.unimatch.backend.domain.Match;
import com.unimatch.backend.domain.Message;
import com.unimatch.backend.domain.User;
import com.unimatch.backend.dto.ChatRoomResponse;
import com.unimatch.backend.dto.MessageResponse;
import com.unimatch.backend.dto.MessageSendRequest;
import com.unimatch.backend.exception.BadRequestException;
import com.unimatch.backend.repository.MatchRepository;
import com.unimatch.backend.repository.MessageRepository;
import com.unimatch.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ChatService {
    private final com.unimatch.backend.repository.BlockRepository blockRepository;
    private final MessageRepository messageRepository;
    private final MatchRepository matchRepository;
    private final UserRepository userRepository;

    public ChatService(MessageRepository messageRepository,
                       MatchRepository matchRepository,
                       UserRepository userRepository,
                       com.unimatch.backend.repository.BlockRepository blockRepository) {
        this.messageRepository = messageRepository;
        this.matchRepository = matchRepository;
        this.userRepository = userRepository;
        this.blockRepository = blockRepository;
    }

    public MessageResponse sendMessage(MessageSendRequest request) {
        Match match = matchRepository.findById(request.getMatchId())
                .orElseThrow(() -> new com.unimatch.backend.exception.NotFoundException("매치를 찾을 수 없습니다."));

        boolean isParticipant =
                match.getUser1Id().equals(request.getSenderId()) ||
                        match.getUser2Id().equals(request.getSenderId());

        if (!isParticipant) {
            throw new com.unimatch.backend.exception.BadRequestException("이 매치의 참여자가 아닙니다.");
        }

        Message message = new Message();
        message.setMatchId(request.getMatchId());
        message.setSenderId(request.getSenderId());
        message.setContent(request.getContent());
        message.setSentAt(LocalDateTime.now());

        Message saved = messageRepository.save(message);

        return new MessageResponse(
                saved.getId(),
                saved.getMatchId(),
                saved.getSenderId(),
                saved.getContent(),
                saved.getSentAt()
        );
    }

    public List<MessageResponse> getMessages(Long matchId) {
        List<Message> messages = messageRepository.findByMatchIdOrderBySentAtAsc(matchId);
        List<MessageResponse> result = new ArrayList<>();

        for (Message message : messages) {
            result.add(new MessageResponse(
                    message.getId(),
                    message.getMatchId(),
                    message.getSenderId(),
                    message.getContent(),
                    message.getSentAt()
            ));
        }

        return result;
    }

    public List<ChatRoomResponse> getChatRooms(Long userId) {
        List<Match> matches = matchRepository.findByUser1IdOrUser2Id(userId, userId);
        List<ChatRoomResponse> result = new ArrayList<>();

        for (Match match : matches) {
            Long otherUserId;

            if (match.getUser1Id().equals(userId)) {
                otherUserId = match.getUser2Id();
            } else {
                otherUserId = match.getUser1Id();
            }

            Optional<User> otherUserOptional = userRepository.findById(otherUserId);
            if (otherUserOptional.isEmpty()) {
                continue;
            }

            User otherUser = otherUserOptional.get();

            boolean blockedBetween = blockRepository
                    .existsByBlockerUserIdAndBlockedUserIdOrBlockedUserIdAndBlockerUserId(
                            userId, otherUser.getId(),
                            userId, otherUser.getId()
                    );

            if (blockedBetween) {
                continue;
            }

            Optional<Message> lastMessageOptional =
                    messageRepository.findTopByMatchIdOrderBySentAtDesc(match.getId());

            String lastMessage = null;
            LocalDateTime lastSentAt = null;

            if (lastMessageOptional.isPresent()) {
                lastMessage = lastMessageOptional.get().getContent();
                lastSentAt = lastMessageOptional.get().getSentAt();
            }

            ChatRoomResponse response = new ChatRoomResponse(
                    match.getId(),
                    otherUser.getId(),
                    otherUser.getNickname(),
                    otherUser.getUniversity(),
                    lastMessage,
                    lastSentAt
            );

            result.add(response);
        }

        return result;
    }
    public MessageResponse sendMessageByToken(Long senderId, Long matchId, String content) {
        Match match = matchRepository.findById(matchId)
                .orElseThrow(() -> new com.unimatch.backend.exception.NotFoundException("매치를 찾을 수 없습니다."));

        boolean isParticipant =
                match.getUser1Id().equals(senderId) ||
                        match.getUser2Id().equals(senderId);

        if (!isParticipant) {
            throw new com.unimatch.backend.exception.BadRequestException("이 매치의 참여자가 아닙니다.");
        }
        Long otherUserId = match.getUser1Id().equals(senderId) ? match.getUser2Id() : match.getUser1Id();

        boolean blockedBetween = blockRepository
                .existsByBlockerUserIdAndBlockedUserIdOrBlockedUserIdAndBlockerUserId(
                        senderId, otherUserId,
                        senderId, otherUserId
                );

        if (blockedBetween) {
            throw new BadRequestException("차단된 유저와는 메시지를 보낼 수 없습니다.");
        }

        Message message = new Message();
        message.setMatchId(matchId);
        message.setSenderId(senderId);
        message.setContent(content);
        message.setSentAt(LocalDateTime.now());

        Message saved = messageRepository.save(message);

        return new MessageResponse(
                saved.getId(),
                saved.getMatchId(),
                saved.getSenderId(),
                saved.getContent(),
                saved.getSentAt()
        );
    }
    public com.unimatch.backend.dto.ChatMessageSocketResponse sendSocketMessage(Long senderId, Long matchId, String content) {
        Match match = matchRepository.findById(matchId)
                .orElseThrow(() -> new com.unimatch.backend.exception.NotFoundException("매치를 찾을 수 없습니다."));

        boolean isParticipant =
                match.getUser1Id().equals(senderId) ||
                        match.getUser2Id().equals(senderId);

        if (!isParticipant) {
            throw new com.unimatch.backend.exception.BadRequestException("이 매치의 참여자가 아닙니다.");
        }

        Long otherUserId = match.getUser1Id().equals(senderId) ? match.getUser2Id() : match.getUser1Id();

        boolean blockedBetween = blockRepository
                .existsByBlockerUserIdAndBlockedUserIdOrBlockedUserIdAndBlockerUserId(
                        senderId, otherUserId,
                        senderId, otherUserId
                );

        if (blockedBetween) {
            throw new com.unimatch.backend.exception.BadRequestException("차단된 유저와는 메시지를 보낼 수 없습니다.");
        }

        Message message = new Message();
        message.setMatchId(matchId);
        message.setSenderId(senderId);
        message.setContent(content);
        message.setSentAt(LocalDateTime.now());

        Message saved = messageRepository.save(message);

        return new com.unimatch.backend.dto.ChatMessageSocketResponse(
                saved.getId(),
                saved.getMatchId(),
                saved.getSenderId(),
                saved.getContent(),
                saved.getSentAt()
        );
    }
}

