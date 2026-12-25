.class public final Lc/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/r;
.implements Lc/c;


# instance fields
.field public final d:Landroidx/lifecycle/N;

.field public final e:Ld/e;

.field public f:Lc/y;

.field public final synthetic g:Lc/z;


# direct methods
.method public constructor <init>(Lc/z;Landroidx/lifecycle/N;Ld/e;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "onBackPressedCallback"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object p1, p0, Lc/x;->g:Lc/z;

    iput-object p2, p0, Lc/x;->d:Landroidx/lifecycle/N;

    iput-object p3, p0, Lc/x;->e:Ld/e;

    invoke-virtual {p2, p0}, Landroidx/lifecycle/N;->a(Landroidx/lifecycle/s;)V

    return-void
.end method


# virtual methods
.method public final cancel()V
    .locals 1

    iget-object v0, p0, Lc/x;->d:Landroidx/lifecycle/N;

    invoke-virtual {v0, p0}, Landroidx/lifecycle/N;->i(Landroidx/lifecycle/s;)V

    iget-object v0, p0, Lc/x;->e:Ld/e;

    iget-object v0, v0, Ld/e;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0, p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/x;->f:Lc/y;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lc/y;->cancel()V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Lc/x;->f:Lc/y;

    return-void
.end method

.method public final f(Landroidx/lifecycle/t;Landroidx/lifecycle/n;)V
    .locals 9

    sget-object p1, Landroidx/lifecycle/n;->ON_START:Landroidx/lifecycle/n;

    if-ne p2, p1, :cond_0

    iget-object v2, p0, Lc/x;->g:Lc/z;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p1, p0, Lc/x;->e:Ld/e;

    const-string p2, "onBackPressedCallback"

    invoke-static {p2, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p2, v2, Lc/z;->b:Lr2/j;

    invoke-virtual {p2, p1}, Lr2/j;->addLast(Ljava/lang/Object;)V

    new-instance p2, Lc/y;

    invoke-direct {p2, v2, p1}, Lc/y;-><init>(Lc/z;Ld/e;)V

    iget-object v0, p1, Ld/e;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0, p2}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lc/z;->d()V

    new-instance v8, La0/e;

    const-string v5, "updateEnabledCallbacks()V"

    const/4 v6, 0x0

    const/4 v1, 0x0

    const-class v3, Lc/z;

    const-string v4, "updateEnabledCallbacks"

    const/4 v7, 0x3

    move-object v0, v8

    invoke-direct/range {v0 .. v7}, La0/e;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    iput-object v8, p1, Ld/e;->c:LE2/j;

    iput-object p2, p0, Lc/x;->f:Lc/y;

    goto :goto_0

    :cond_0
    sget-object p1, Landroidx/lifecycle/n;->ON_STOP:Landroidx/lifecycle/n;

    if-ne p2, p1, :cond_1

    iget-object p1, p0, Lc/x;->f:Lc/y;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Lc/y;->cancel()V

    goto :goto_0

    :cond_1
    sget-object p1, Landroidx/lifecycle/n;->ON_DESTROY:Landroidx/lifecycle/n;

    if-ne p2, p1, :cond_2

    invoke-virtual {p0}, Lc/x;->cancel()V

    :cond_2
    :goto_0
    return-void
.end method
