.class public final LP1/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/e;


# instance fields
.field public final d:Landroidx/lifecycle/N;

.field public final e:LQ2/X;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/N;LQ2/X;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LP1/a;->d:Landroidx/lifecycle/N;

    iput-object p2, p0, LP1/a;->e:LQ2/X;

    return-void
.end method


# virtual methods
.method public final c(Landroidx/lifecycle/t;)V
    .locals 1

    iget-object p1, p0, LP1/a;->e:LQ2/X;

    const/4 v0, 0x0

    invoke-interface {p1, v0}, LQ2/X;->b(Ljava/util/concurrent/CancellationException;)V

    return-void
.end method
