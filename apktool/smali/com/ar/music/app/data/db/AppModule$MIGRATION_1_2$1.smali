.class public final Lcom/ar/music/app/data/db/AppModule$MIGRATION_1_2$1;
.super Lv1/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ar/music/app/data/db/AppModule;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lv1/a;-><init>()V

    return-void
.end method


# virtual methods
.method public migrate(Ly1/a;)V
    .locals 1

    const-string v0, "db"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "CREATE TABLE IF NOT EXISTS `profiles` (`id` TEXT NOT NULL, `username` TEXT NOT NULL, `displayName` TEXT NOT NULL, `bio` TEXT NOT NULL, `location` TEXT NOT NULL, `avatarFile` TEXT, `themeKey` TEXT NOT NULL, `genresJson` TEXT NOT NULL, `artistsJson` TEXT NOT NULL, `isPrivate` INTEGER NOT NULL, `showListeningHistory` INTEGER NOT NULL, `showRecentlyPlayed` INTEGER NOT NULL, `showProfilePicture` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))"

    invoke-interface {p1, v0}, Ly1/a;->g(Ljava/lang/String;)V

    return-void
.end method
