.class public final Lr/y0;
.super Lw2/h;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public e:J

.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lo0/s;


# direct methods
.method public constructor <init>(Lo0/s;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lr/y0;->h:Lo0/s;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/h;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance v0, Lr/y0;

    iget-object v1, p0, Lr/y0;->h:Lo0/s;

    invoke-direct {v0, v1, p2}, Lr/y0;-><init>(Lo0/s;Lu2/d;)V

    iput-object p1, v0, Lr/y0;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lo0/A;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lr/y0;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lr/y0;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lr/y0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lr/y0;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-wide v3, p0, Lr/y0;->e:J

    iget-object v1, p0, Lr/y0;->g:Ljava/lang/Object;

    check-cast v1, Lo0/A;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lr/y0;->g:Ljava/lang/Object;

    check-cast p1, Lo0/A;

    iget-object v1, p0, Lr/y0;->h:Lo0/s;

    iget-wide v3, v1, Lo0/s;->b:J

    invoke-virtual {p1}, Lo0/A;->j()Lv0/N0;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-wide/16 v5, 0x28

    add-long/2addr v5, v3

    move-object v1, p1

    move-wide v3, v5

    :cond_2
    iput-object v1, p0, Lr/y0;->g:Ljava/lang/Object;

    iput-wide v3, p0, Lr/y0;->e:J

    iput v2, p0, Lr/y0;->f:I

    const/4 p1, 0x3

    invoke-static {v1, p0, p1}, Lr/V0;->c(Lo0/A;Lw2/h;I)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_0
    check-cast p1, Lo0/s;

    iget-wide v5, p1, Lo0/s;->b:J

    cmp-long v5, v5, v3

    if-ltz v5, :cond_2

    return-object p1
.end method
