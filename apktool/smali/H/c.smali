.class public abstract LH/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LD0/w;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LD0/w;

    new-instance v1, LD0/v;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    invoke-direct {v0, v1}, LD0/w;-><init>(LD0/v;)V

    sput-object v0, LH/c;->a:LD0/w;

    return-void
.end method
