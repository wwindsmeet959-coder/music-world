.class public final LF/m;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:LF/p;


# direct methods
.method public constructor <init>(LF/p;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LF/m;->e:LF/p;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance v0, LF/m;

    iget-object v1, p0, LF/m;->e:LF/p;

    invoke-direct {v0, v1, p2}, LF/m;-><init>(LF/p;Lu2/d;)V

    iput-object p1, v0, LF/m;->d:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LF/m;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LF/m;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LF/m;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, LF/m;->d:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    new-instance v0, LF/j;

    iget-object v1, p0, LF/m;->e:LF/p;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LF/j;-><init>(LF/p;Lu2/d;)V

    const/4 v3, 0x3

    invoke-static {p1, v2, v2, v0, v3}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    new-instance v0, LF/k;

    invoke-direct {v0, v1, v2}, LF/k;-><init>(LF/p;Lu2/d;)V

    invoke-static {p1, v2, v2, v0, v3}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    new-instance v0, LF/l;

    invoke-direct {v0, v1, v2}, LF/l;-><init>(LF/p;Lu2/d;)V

    invoke-static {p1, v2, v2, v0, v3}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    move-result-object p1

    return-object p1
.end method
