.class public final Lh1/T;
.super Lh1/a0;
.source "SourceFile"


# instance fields
.field public final b:Ljava/lang/Throwable;


# direct methods
.method public constructor <init>(Ljava/lang/Throwable;I)V
    .locals 1

    const-string v0, "readException"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0, p2}, Lh1/a0;-><init>(I)V

    iput-object p1, p0, Lh1/T;->b:Ljava/lang/Throwable;

    return-void
.end method
