.class public abstract Lu3/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:[B


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Lu3/k;->g:Lu3/k;

    const-string v0, "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/"

    invoke-static {v0}, Lu1/c;->g(Ljava/lang/String;)Lu3/k;

    move-result-object v0

    iget-object v0, v0, Lu3/k;->d:[B

    sput-object v0, Lu3/a;->a:[B

    const-string v0, "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_"

    invoke-static {v0}, Lu1/c;->g(Ljava/lang/String;)Lu3/k;

    return-void
.end method
