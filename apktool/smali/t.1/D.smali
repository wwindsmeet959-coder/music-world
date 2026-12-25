.class public final Lt/D;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ls0/G;

.field public final b:Ls0/Q;

.field public final c:J

.field public d:Z


# direct methods
.method public constructor <init>(Ls0/G;Ls0/Q;J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lt/D;->a:Ls0/G;

    iput-object p2, p0, Lt/D;->b:Ls0/Q;

    iput-wide p3, p0, Lt/D;->c:J

    const/4 p1, 0x1

    iput-boolean p1, p0, Lt/D;->d:Z

    return-void
.end method
