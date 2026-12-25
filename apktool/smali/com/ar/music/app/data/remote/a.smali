.class public final synthetic Lcom/ar/music/app/data/remote/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, Lcom/ar/music/app/data/remote/a;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/remote/a;->d:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lorg/json/JSONObject;

    invoke-static {p1}, Lcom/ar/music/app/data/remote/YtMusicClient;->g(Lorg/json/JSONObject;)Ljava/lang/CharSequence;

    move-result-object p1

    return-object p1

    :pswitch_0
    check-cast p1, Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;

    invoke-static {p1}, Lcom/ar/music/app/data/remote/YtMusicClient;->f(Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;)Ljava/lang/CharSequence;

    move-result-object p1

    return-object p1

    :pswitch_1
    check-cast p1, Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;

    invoke-static {p1}, Lcom/ar/music/app/data/remote/YtMusicClient;->k(Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;)Ljava/lang/CharSequence;

    move-result-object p1

    return-object p1

    :pswitch_2
    check-cast p1, Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;

    invoke-static {p1}, Lcom/ar/music/app/data/remote/YtMusicClient;->b(Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;)Ljava/lang/CharSequence;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
