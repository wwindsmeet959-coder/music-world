.class public final Landroid/support/v4/os/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final d:I

.field public final e:Landroid/os/Bundle;

.field public final synthetic f:Landroid/support/v4/os/e;


# direct methods
.method public constructor <init>(Landroid/support/v4/os/e;ILandroid/os/Bundle;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroid/support/v4/os/d;->f:Landroid/support/v4/os/e;

    iput p2, p0, Landroid/support/v4/os/d;->d:I

    iput-object p3, p0, Landroid/support/v4/os/d;->e:Landroid/os/Bundle;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget v0, p0, Landroid/support/v4/os/d;->d:I

    iget-object v1, p0, Landroid/support/v4/os/d;->e:Landroid/os/Bundle;

    iget-object v2, p0, Landroid/support/v4/os/d;->f:Landroid/support/v4/os/e;

    invoke-virtual {v2, v0, v1}, Landroid/support/v4/os/e;->onReceiveResult(ILandroid/os/Bundle;)V

    return-void
.end method
