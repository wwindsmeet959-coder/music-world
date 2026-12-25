.class public abstract LI0/l;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final d:LI0/i;

.field public static final e:LI0/A;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LI0/i;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LI0/l;->d:LI0/i;

    new-instance v0, LI0/A;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LI0/l;->e:LI0/A;

    return-void
.end method
