.class public final Lr/i;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lr/Y0;

.field public final synthetic g:Lr/k;

.field public final synthetic h:Lr/d;

.field public final synthetic i:LQ2/X;


# direct methods
.method public constructor <init>(Lr/Y0;Lr/k;Lr/d;LQ2/X;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lr/i;->f:Lr/Y0;

    iput-object p2, p0, Lr/i;->g:Lr/k;

    iput-object p3, p0, Lr/i;->h:Lr/d;

    iput-object p4, p0, Lr/i;->i:LQ2/X;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 7

    new-instance v6, Lr/i;

    iget-object v3, p0, Lr/i;->h:Lr/d;

    iget-object v4, p0, Lr/i;->i:LQ2/X;

    iget-object v1, p0, Lr/i;->f:Lr/Y0;

    iget-object v2, p0, Lr/i;->g:Lr/k;

    move-object v0, v6

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lr/i;-><init>(Lr/Y0;Lr/k;Lr/d;LQ2/X;Lu2/d;)V

    iput-object p1, v6, Lr/i;->e:Ljava/lang/Object;

    return-object v6
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lr/t0;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lr/i;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lr/i;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lr/i;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lr/i;->d:I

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

    iget-object p1, p0, Lr/i;->e:Ljava/lang/Object;

    check-cast p1, Lr/t0;

    iget-object v1, p0, Lr/i;->h:Lr/d;

    iget-object v3, p0, Lr/i;->g:Lr/k;

    invoke-static {v3, v1}, Lr/k;->I0(Lr/k;Lr/d;)F

    move-result v4

    iget-object v5, p0, Lr/i;->f:Lr/Y0;

    iput v4, v5, Lr/Y0;->e:F

    new-instance v4, LS/h;

    iget-object v6, p0, Lr/i;->i:LQ2/X;

    const/4 v7, 0x5

    invoke-direct {v4, v3, v6, p1, v7}, LS/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    new-instance p1, Lh3/e;

    const/4 v6, 0x3

    invoke-direct {p1, v3, v5, v1, v6}, Lh3/e;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iput v2, p0, Lr/i;->d:I

    invoke-virtual {v5, v4, p1, p0}, Lr/Y0;->a(LS/h;Lh3/e;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
