.class final Lcom/ar/music/app/data/ProfileRepository$delete$2;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/ProfileRepository;->delete(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lw2/i;",
        "LD2/e;"
    }
.end annotation

.annotation runtime Lw2/e;
    c = "com.ar.music.app.data.ProfileRepository$delete$2"
    f = "ProfileRepository.kt"
    l = {
        0x9d,
        0x9f
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field final synthetic $id:Ljava/lang/String;

.field label:I

.field final synthetic this$0:Lcom/ar/music/app/data/ProfileRepository;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/ProfileRepository;Ljava/lang/String;Lu2/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ar/music/app/data/ProfileRepository;",
            "Ljava/lang/String;",
            "Lu2/d;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ar/music/app/data/ProfileRepository$delete$2;->this$0:Lcom/ar/music/app/data/ProfileRepository;

    iput-object p2, p0, Lcom/ar/music/app/data/ProfileRepository$delete$2;->$id:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lu2/d;",
            ")",
            "Lu2/d;"
        }
    .end annotation

    new-instance p1, Lcom/ar/music/app/data/ProfileRepository$delete$2;

    iget-object v0, p0, Lcom/ar/music/app/data/ProfileRepository$delete$2;->this$0:Lcom/ar/music/app/data/ProfileRepository;

    iget-object v1, p0, Lcom/ar/music/app/data/ProfileRepository$delete$2;->$id:Ljava/lang/String;

    invoke-direct {p1, v0, v1, p2}, Lcom/ar/music/app/data/ProfileRepository$delete$2;-><init>(Lcom/ar/music/app/data/ProfileRepository;Ljava/lang/String;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(LQ2/w;Lu2/d;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQ2/w;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/ProfileRepository$delete$2;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lcom/ar/music/app/data/ProfileRepository$delete$2;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lcom/ar/music/app/data/ProfileRepository$delete$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/ProfileRepository$delete$2;->invoke(LQ2/w;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lcom/ar/music/app/data/ProfileRepository$delete$2;->label:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/ar/music/app/data/ProfileRepository$delete$2;->this$0:Lcom/ar/music/app/data/ProfileRepository;

    invoke-static {p1}, Lcom/ar/music/app/data/ProfileRepository;->access$getDao$p(Lcom/ar/music/app/data/ProfileRepository;)Lcom/ar/music/app/data/db/ProfileDao;

    move-result-object p1

    iget-object v1, p0, Lcom/ar/music/app/data/ProfileRepository$delete$2;->$id:Ljava/lang/String;

    iput v3, p0, Lcom/ar/music/app/data/ProfileRepository$delete$2;->label:I

    invoke-interface {p1, v1, p0}, Lcom/ar/music/app/data/db/ProfileDao;->findById(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_0
    check-cast p1, Lcom/ar/music/app/data/db/ProfileEntity;

    const/4 v1, 0x0

    if-eqz p1, :cond_4

    invoke-static {p1}, Lcom/ar/music/app/data/db/DbKt;->toModel(Lcom/ar/music/app/data/db/ProfileEntity;)Lcom/ar/music/app/data/UserProfile;

    move-result-object p1

    goto :goto_1

    :cond_4
    move-object p1, v1

    :goto_1
    iget-object v3, p0, Lcom/ar/music/app/data/ProfileRepository$delete$2;->this$0:Lcom/ar/music/app/data/ProfileRepository;

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Lcom/ar/music/app/data/UserProfile;->getAvatarFile()Ljava/lang/String;

    move-result-object v1

    :cond_5
    invoke-virtual {v3, v1}, Lcom/ar/music/app/data/ProfileRepository;->deleteAvatarFile(Ljava/lang/String;)V

    iget-object p1, p0, Lcom/ar/music/app/data/ProfileRepository$delete$2;->this$0:Lcom/ar/music/app/data/ProfileRepository;

    invoke-static {p1}, Lcom/ar/music/app/data/ProfileRepository;->access$getDao$p(Lcom/ar/music/app/data/ProfileRepository;)Lcom/ar/music/app/data/db/ProfileDao;

    move-result-object p1

    iget-object v1, p0, Lcom/ar/music/app/data/ProfileRepository$delete$2;->$id:Ljava/lang/String;

    iput v2, p0, Lcom/ar/music/app/data/ProfileRepository$delete$2;->label:I

    invoke-interface {p1, v1, p0}, Lcom/ar/music/app/data/db/ProfileDao;->delete(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    return-object v0

    :cond_6
    :goto_2
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
