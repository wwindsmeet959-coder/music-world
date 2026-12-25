.class public final Lz1/e;
.super Ljava/lang/RuntimeException;
.source "SourceFile"


# instance fields
.field public final d:I

.field public final e:Ljava/lang/Throwable;


# direct methods
.method public constructor <init>(Ljava/lang/Throwable;I)V
    .locals 1

    const-string v0, "callbackName"

    invoke-static {p2, v0}, LB/j;->s(ILjava/lang/String;)V

    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    iput p2, p0, Lz1/e;->d:I

    iput-object p1, p0, Lz1/e;->e:Ljava/lang/Throwable;

    return-void
.end method


# virtual methods
.method public final getCause()Ljava/lang/Throwable;
    .locals 1

    iget-object v0, p0, Lz1/e;->e:Ljava/lang/Throwable;

    return-object v0
.end method
