.class public final Lr/M;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:LE2/w;

.field public e:I

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LE2/w;

.field public final synthetic h:Lr/n0;


# direct methods
.method public constructor <init>(LE2/w;Lr/n0;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lr/M;->g:LE2/w;

    iput-object p2, p0, Lr/M;->h:Lr/n0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance v0, Lr/M;

    iget-object v1, p0, Lr/M;->g:LE2/w;

    iget-object v2, p0, Lr/M;->h:Lr/n0;

    invoke-direct {v0, v1, v2, p2}, Lr/M;-><init>(LE2/w;Lr/n0;Lu2/d;)V

    iput-object p1, v0, Lr/M;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LD2/c;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lr/M;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lr/M;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lr/M;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lr/M;->e:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v1, p0, Lr/M;->d:LE2/w;

    iget-object v3, p0, Lr/M;->f:Ljava/lang/Object;

    check-cast v3, LD2/c;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lr/M;->f:Ljava/lang/Object;

    check-cast p1, LD2/c;

    move-object v3, p1

    :goto_0
    iget-object v1, p0, Lr/M;->g:LE2/w;

    iget-object p1, v1, LE2/w;->d:Ljava/lang/Object;

    instance-of v4, p1, Lr/u;

    if-nez v4, :cond_6

    instance-of v4, p1, Lr/r;

    if-nez v4, :cond_6

    instance-of v4, p1, Lr/s;

    const/4 v5, 0x0

    if-eqz v4, :cond_2

    check-cast p1, Lr/s;

    goto :goto_1

    :cond_2
    move-object p1, v5

    :goto_1
    if-eqz p1, :cond_3

    invoke-interface {v3, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    iget-object p1, p0, Lr/M;->h:Lr/n0;

    iget-object p1, p1, Lr/n0;->w:LS2/e;

    if-eqz p1, :cond_5

    iput-object v3, p0, Lr/M;->f:Ljava/lang/Object;

    iput-object v1, p0, Lr/M;->d:LE2/w;

    iput v2, p0, Lr/M;->e:I

    invoke-virtual {p1, p0}, LS2/e;->a(Lw2/i;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_2
    move-object v5, p1

    check-cast v5, Lr/v;

    :cond_5
    iput-object v5, v1, LE2/w;->d:Ljava/lang/Object;

    goto :goto_0

    :cond_6
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
