.class public final Lr/B0;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:Lw2/i;

.field public final synthetic f:Lr/W;

.field public final synthetic g:Lo0/s;


# direct methods
.method public constructor <init>(LD2/f;Lr/W;Lo0/s;Lu2/d;)V
    .locals 0

    check-cast p1, Lw2/i;

    iput-object p1, p0, Lr/B0;->e:Lw2/i;

    iput-object p2, p0, Lr/B0;->f:Lr/W;

    iput-object p3, p0, Lr/B0;->g:Lo0/s;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance p1, Lr/B0;

    iget-object v0, p0, Lr/B0;->f:Lr/W;

    iget-object v1, p0, Lr/B0;->e:Lw2/i;

    iget-object v2, p0, Lr/B0;->g:Lo0/s;

    invoke-direct {p1, v1, v0, v2, p2}, Lr/B0;-><init>(LD2/f;Lr/W;Lo0/s;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lr/B0;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lr/B0;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lr/B0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lr/B0;->d:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lr/B0;->g:Lo0/s;

    iget-wide v3, p1, Lo0/s;->c:J

    new-instance p1, Lb0/c;

    invoke-direct {p1, v3, v4}, Lb0/c;-><init>(J)V

    iput v2, p0, Lr/B0;->d:I

    iget-object v1, p0, Lr/B0;->e:Lw2/i;

    iget-object v2, p0, Lr/B0;->f:Lr/W;

    invoke-interface {v1, v2, p1, p0}, LD2/f;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
