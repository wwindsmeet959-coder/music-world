.class public final LV1/M1;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:LV1/j4;

.field public final synthetic e:LV1/S2;

.field public final synthetic f:Lcom/ar/music/app/data/Track;


# direct methods
.method public constructor <init>(LV1/j4;LV1/S2;Lcom/ar/music/app/data/Track;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LV1/M1;->d:LV1/j4;

    iput-object p2, p0, LV1/M1;->e:LV1/S2;

    iput-object p3, p0, LV1/M1;->f:Lcom/ar/music/app/data/Track;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance p1, LV1/M1;

    iget-object v0, p0, LV1/M1;->e:LV1/S2;

    iget-object v1, p0, LV1/M1;->f:Lcom/ar/music/app/data/Track;

    iget-object v2, p0, LV1/M1;->d:LV1/j4;

    invoke-direct {p1, v2, v0, v1, p2}, LV1/M1;-><init>(LV1/j4;LV1/S2;Lcom/ar/music/app/data/Track;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LV1/M1;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LV1/M1;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LV1/M1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, LV1/M1;->d:LV1/j4;

    iget-boolean v0, p1, LV1/j4;->o:Z

    if-nez v0, :cond_0

    iget-boolean p1, p1, LV1/j4;->q:Z

    if-eqz p1, :cond_1

    :cond_0
    iget-object p1, p0, LV1/M1;->e:LV1/S2;

    iget-object v0, p0, LV1/M1;->f:Lcom/ar/music/app/data/Track;

    invoke-virtual {p1, v0}, LV1/S2;->p(Lcom/ar/music/app/data/Track;)V

    :cond_1
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
