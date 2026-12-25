.class public final synthetic Lc/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/r;


# instance fields
.field public final synthetic d:Lc/z;

.field public final synthetic e:Lcom/ar/music/app/MainActivity;


# direct methods
.method public synthetic constructor <init>(Lc/z;Lcom/ar/music/app/MainActivity;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/f;->d:Lc/z;

    iput-object p2, p0, Lc/f;->e:Lcom/ar/music/app/MainActivity;

    return-void
.end method


# virtual methods
.method public final f(Landroidx/lifecycle/t;Landroidx/lifecycle/n;)V
    .locals 2

    iget-object p1, p0, Lc/f;->d:Lc/z;

    iget-object v0, p0, Lc/f;->e:Lcom/ar/music/app/MainActivity;

    sget-object v1, Landroidx/lifecycle/n;->ON_CREATE:Landroidx/lifecycle/n;

    if-ne p2, v1, :cond_0

    sget-object p2, Lc/g;->a:Lc/g;

    invoke-virtual {p2, v0}, Lc/g;->a(Landroid/app/Activity;)Landroid/window/OnBackInvokedDispatcher;

    move-result-object p2

    const-string v0, "invoker"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object p2, p1, Lc/z;->e:Landroid/window/OnBackInvokedDispatcher;

    iget-boolean p2, p1, Lc/z;->g:Z

    invoke-virtual {p1, p2}, Lc/z;->c(Z)V

    :cond_0
    return-void
.end method
