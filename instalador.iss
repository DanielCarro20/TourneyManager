[Setup]
AppId={{7C4F2A9E-5B31-4E8D-A6C0-2D91F3B8E745}
AppName=TourneyManager
AppVersion=1.0.0
AppPublisher=Daniel Carazo y WiizMark
DefaultDirName={autopf}\TourneyManager
DefaultGroupName=TourneyManager
SetupIconFile=recursos\icono.ico
UninstallDisplayIcon={app}\TourneyManager.exe
OutputDir=dist
OutputBaseFilename=TourneyManager-1.0.0-setup
Compression=lzma
SolidCompression=yes
WizardStyle=modern
ArchitecturesInstallIn64BitMode=x64compatible
 
[Languages]
Name: "spanish"; MessagesFile: "compiler:Languages\Spanish.isl"
 
[Tasks]
Name: "desktopicon"; Description: "Crear un icono en el escritorio"
 
[Files]
Source: "dist\imagen\TourneyManager\*"; DestDir: "{app}"; Flags: recursesubdirs ignoreversion
 
[Icons]
Name: "{group}\TourneyManager"; Filename: "{app}\TourneyManager.exe"
Name: "{autodesktop}\TourneyManager"; Filename: "{app}\TourneyManager.exe"; Tasks: desktopicon
 
[Run]
Filename: "{app}\TourneyManager.exe"; Description: "Abrir TourneyManager"; Flags: nowait postinstall skipifsilent
