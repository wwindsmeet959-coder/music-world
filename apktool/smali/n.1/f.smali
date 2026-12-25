.class public final Ln/f;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lo/h0;

.field public final synthetic g:LJ/c0;


# direct methods
.method public constructor <init>(Lo/h0;LJ/c0;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Ln/f;->f:Lo/h0;

    iput-object p2, p0, Ln/f;->g:LJ/c0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance v0, Ln/f;

    iget-object v1, p0, Ln/f;->f:Lo/h0;

    iget-object v2, p0, Ln/f;->g:LJ/c0;

    invoke-direct {v0, v1, v2, p2}, Ln/f;-><init>(Lo/h0;LJ/c0;Lu2/d;)V

    iput-object p1, v0, Ln/f;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LJ/o0;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Ln/f;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Ln/f;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Ln/f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Ln/f;->d:I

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

    iget-object p1, p0, Ln/f;->e:Ljava/lang/Object;

    check-cast p1, LJ/o0;

    new-instance v1, Ln/e;

    iget-object v3, p0, Ln/f;->f:Lo/h0;

    const/4 v4, 0x0

    invoke-direct {v1, v3, v4}, Ln/e;-><init>(Lo/h0;I)V

    invoke-static {v1}, LJ/d;->W(LD2/a;)LA/G;

    move-result-object v1

    new-instance v4, LT2/d;

    iget-object v5, p0, Ln/f;->g:LJ/c0;

    const/4 v6, 0x3

    invoke-direct {v4, p1, v3, v5, v6}, LT2/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iput v2, p0, Ln/f;->d:I

    invoke-virtual {v1, v4, p0}, LA/G;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
