.class public final LI1/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field public final d:LI1/e;


# direct methods
.method public constructor <init>(LI1/e;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LI1/j;->d:LI1/e;

    return-void
.end method


# virtual methods
.method public final close()V
    .locals 1

    iget-object v0, p0, LI1/j;->d:LI1/e;

    invoke-virtual {v0}, LI1/e;->close()V

    return-void
.end method
