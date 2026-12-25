.class public final LF/o;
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

    iput-object p1, p0, LF/o;->e:LF/p;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance v0, LF/o;

    iget-object v1, p0, LF/o;->e:LF/p;

    invoke-direct {v0, v1, p2}, LF/o;-><init>(LF/p;Lu2/d;)V

    iput-object p1, v0, LF/o;->d:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LF/o;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LF/o;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LF/o;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, LF/o;->d:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    new-instance v0, LF/n;

    iget-object v1, p0, LF/o;->e:LF/p;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LF/n;-><init>(LF/p;Lu2/d;)V

    const/4 v1, 0x3

    invoke-static {p1, v2, v2, v0, v1}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    move-result-object p1

    return-object p1
.end method
