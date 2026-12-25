.class public abstract LS/o;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LA/A;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    sget-object v0, LS/d;->g:LS/d;

    sget-object v1, LS/e;->g:LS/e;

    new-instance v2, LA/A;

    const/4 v3, 0x7

    invoke-direct {v2, v0, v1, v3}, LA/A;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    sput-object v2, LS/o;->a:LA/A;

    return-void
.end method
