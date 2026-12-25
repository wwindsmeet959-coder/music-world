.class public final enum LV1/C1;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum d:LV1/C1;

.field public static final enum e:LV1/C1;

.field public static final enum f:LV1/C1;

.field public static final enum g:LV1/C1;

.field public static final enum h:LV1/C1;

.field public static final synthetic i:[LV1/C1;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, LV1/C1;

    const-string v1, "LIKED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LV1/C1;->d:LV1/C1;

    new-instance v1, LV1/C1;

    const-string v2, "PLAYLISTS"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LV1/C1;->e:LV1/C1;

    new-instance v2, LV1/C1;

    const-string v3, "ALBUMS"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LV1/C1;->f:LV1/C1;

    new-instance v3, LV1/C1;

    const-string v4, "ARTISTS"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, LV1/C1;->g:LV1/C1;

    new-instance v4, LV1/C1;

    const-string v5, "DOWNLOADS"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v4, LV1/C1;->h:LV1/C1;

    filled-new-array {v0, v1, v2, v3, v4}, [LV1/C1;

    move-result-object v0

    sput-object v0, LV1/C1;->i:[LV1/C1;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LV1/C1;
    .locals 1

    const-class v0, LV1/C1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LV1/C1;

    return-object p0
.end method

.method public static values()[LV1/C1;
    .locals 1

    sget-object v0, LV1/C1;->i:[LV1/C1;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LV1/C1;

    return-object v0
.end method
