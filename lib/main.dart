import 'package:flutter/material.dart';
import 'package:cluborbitchat_ui/cluborbitchat_ui.dart';

const String _envFile = String.fromEnvironment(
  'ENV_FILE',
  defaultValue: '.dev.env',
);

const String _matrixHomeserver = String.fromEnvironment(
  'MATRIX_HOMESERVER',
  defaultValue: 'https://matrix.org',
);

void main() {
  WidgetsFlutterBinding.ensureInitialized();
  runApp(
    const PlayerChatApp(
      config: PlayerChatConfig(
        matrixHomeserver: _matrixHomeserver,
        serverHost: 'api.playerui.local',
        useHttps: true,
        mediaUploadMode: MediaUploadMode.matrix,
      ),
      envFile: _envFile,
      title: 'Player Chat Example',
    ),
  );
}
