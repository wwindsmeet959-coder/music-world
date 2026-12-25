.class public final LF0/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LF0/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LF0/b;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LF0/b;->a:LF0/b;

    return-void
.end method


# virtual methods
.method public final a(LF0/e;)Landroid/text/SegmentFinder;
    .locals 1

    new-instance v0, LF0/a;

    invoke-direct {v0, p1}, LF0/a;-><init>(LF0/e;)V

    return-object v0
.end method
