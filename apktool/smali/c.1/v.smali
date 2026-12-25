.class public final Lc/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/window/OnBackAnimationCallback;


# instance fields
.field public final synthetic a:LD2/c;

.field public final synthetic b:LD2/c;

.field public final synthetic c:LD2/a;

.field public final synthetic d:LD2/a;


# direct methods
.method public constructor <init>(LD2/c;LD2/c;LD2/a;LD2/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/v;->a:LD2/c;

    iput-object p2, p0, Lc/v;->b:LD2/c;

    iput-object p3, p0, Lc/v;->c:LD2/a;

    iput-object p4, p0, Lc/v;->d:LD2/a;

    return-void
.end method


# virtual methods
.method public final onBackCancelled()V
    .locals 1

    iget-object v0, p0, Lc/v;->d:LD2/a;

    invoke-interface {v0}, LD2/a;->a()Ljava/lang/Object;

    return-void
.end method

.method public final onBackInvoked()V
    .locals 1

    iget-object v0, p0, Lc/v;->c:LD2/a;

    invoke-interface {v0}, LD2/a;->a()Ljava/lang/Object;

    return-void
.end method

.method public final onBackProgressed(Landroid/window/BackEvent;)V
    .locals 2

    const-string v0, "backEvent"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Lc/v;->b:LD2/c;

    new-instance v1, Lc/b;

    invoke-direct {v1, p1}, Lc/b;-><init>(Landroid/window/BackEvent;)V

    invoke-interface {v0, v1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final onBackStarted(Landroid/window/BackEvent;)V
    .locals 2

    const-string v0, "backEvent"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Lc/v;->a:LD2/c;

    new-instance v1, Lc/b;

    invoke-direct {v1, p1}, Lc/b;-><init>(Landroid/window/BackEvent;)V

    invoke-interface {v0, v1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
